import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.util.MessageList;
import com.alfindustries.achatclient.util.Messages.Message;
import com.alfindustries.achatclient.util.Messages.MessageHandler;
import com.alfindustries.achatclient.util.User;
import com.alfindustries.achatclient.util.UserList;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Message List Testing")
public class BackendTest {
    private final Gson gson = new Gson();

    private User user;
    private String message;

    private Message messageObj;

    private MessageList messageList;

    private UserList userList;

    /**
     * Initializes variables to "virtualize" a server
     */
    @BeforeEach
    void setup() {
        user = new User("temp", new JsonObject());
        message = "test";

        user.addProperty("username", "temp");

        messageObj = new Message("message", user, message);
        messageList = new MessageList();

        userList = new UserList();
        userList.addUser("test1");
        userList.addUser("test2");
        userList.addUser("test3");
    }

    /**
     * Verifies the serialization / deserialization of messages to and from server
     * @see MessageHandler#sendMessage(String, User, String)
     */
    @DisplayName("Verify Serialization and Deserialization")
    @Test
    void prepMessage() {
        String output = MessageHandler.sendMessage("message", user, message);

        String theoreticalOutput = "{\"messageType\":\"message\",\"user\":{\"id\":\"temp\",\"properties\":{\"username\":\"temp\"}},\"message\":\"test\"}";
        assertEquals(theoreticalOutput, output);

        Message deserializedMessage = gson.fromJson(output, Message.class);
        assertEquals(deserializedMessage, messageObj);
    }

    /**
     * Verifies the proper behavior when message type "welcome" comes from server
     * @see MessageHandler#receiveMessage(String, MessageList, UserList)
     */
    @DisplayName("Welcome Message")
    @Test
    void welcomeMessage() {
        Message welcome = new Message("welcome", user, message);

        MessageHandler.receiveMessage(gson.toJson(welcome), messageList, userList);
        assertEquals("temp", ChatTui.userInfo.id());
    }

    /**
     * Verifies the proper behavior when message type "message" comes from server
     * @see MessageHandler#receiveMessage(String, MessageList, UserList)
     */
    @DisplayName("Text Message")
    @Test
    void incomingMessage() {
        MessageHandler.receiveMessage(gson.toJson(messageObj), messageList, userList);

        assertEquals(1, messageList.getMessageList().size());
        assertEquals("temp> test", messageList.getMessageList().getFirst());
    }

    /**
     * Verifies the proper behavior when message type "connection" comes from server
     * @see MessageHandler#receiveMessage(String, MessageList, UserList)
     */
    @DisplayName("Connection Message")
    @Test
    void connectionMessage() {
        user.addProperty("userList", gson.toJsonTree(userList));
        Message connection = new Message("connection", user, "");

        MessageHandler.receiveMessage(gson.toJson(connection), messageList, userList);

        userList.addUser("temp");

        assertEquals(1, messageList.getMessageList().size());
        assertEquals("+temp", messageList.getMessageList().getFirst());

        Set<String> actualList = Set.copyOf(userList.getUserList());
        Set<String> expectedList = Set.copyOf(userList.getUserList());

        assertEquals(expectedList, actualList);
    }

    /**
     * Verifies the proper behavior when message type "disconnection" comes from server
     * @see MessageHandler#receiveMessage(String, MessageList, UserList)
     */
    @DisplayName("Disconnection Message")
    @Test
    void disconnectionMessage() {
        connectionMessage();

        messageList.clearList();

        Message connection = new Message("disconnection", user, "");

        MessageHandler.receiveMessage(gson.toJson(connection), messageList, userList);

        assertEquals(1, messageList.getMessageList().size());
        assertEquals("-temp", messageList.getMessageList().getFirst());

        userList.removeUser("temp");

        Set<String> actualList = Set.copyOf(userList.getUserList());
        Set<String> expectedList = Set.copyOf(userList.getUserList());

        assertEquals(expectedList, actualList);
    }

    /**
     * Verifies the proper behavior when message type "messageList" comes from server
     * @see MessageHandler#receiveMessage(String, MessageList, UserList)
     */
    @DisplayName("Receive Message List")
    @Test
    void messageListRequest() {
        Deque<String> expectedMessageList = new ArrayDeque<>(List.of("test1", "test2", "test3"));
        Message request = new Message("messageList", user, gson.toJson(expectedMessageList));

        MessageHandler.receiveMessage(gson.toJson(request), messageList, userList);

        assertIterableEquals(expectedMessageList, messageList.getMessageList());
    }
}
