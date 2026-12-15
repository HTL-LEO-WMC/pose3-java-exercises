package at.htlleonding.io;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serial;
import java.io.Serializable;

/** Stands in for a class an attacker names in a stream: its readObject runs before your cast. */
public class Rogue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Serial
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        System.out.println("!!! Rogue.readObject ran: this could have been Runtime.exec");
    }
}
