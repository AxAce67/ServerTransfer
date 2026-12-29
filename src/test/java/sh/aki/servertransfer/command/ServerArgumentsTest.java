package sh.aki.servertransfer.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServerArgumentsTest {
    @Test
    void acceptsLastSlotAndPreservesOriginalAddress() {
        var target = ServerArguments.parseAdd(new String[]{"add", "Hub", "127.0.0.1:25566", "53"});
        assertEquals(new ServerArguments.Target("hub", "127.0.0.1:25566", true, 53), target);
    }

    @Test
    void reservedNamesAndInvalidSlotsHaveDistinctErrors() {
        for (String name : new String[]{"HELP", "Edit", "bad.id"}) {
            var result = ServerArguments.parseAdd(new String[]{"add", name, "localhost"});
            assertEquals("add.bad-id", assertInstanceOf(ServerArguments.Error.class, result).key());
        }
        for (String slot : new String[]{"-1", "54", "abc", "99999999999"}) {
            var result = ServerArguments.parseAdd(new String[]{"add", "hub", "localhost", slot});
            assertEquals("add.bad-slot", assertInstanceOf(ServerArguments.Error.class, result).key());
        }
    }
}
