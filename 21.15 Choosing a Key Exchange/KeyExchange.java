/**
 * A Diffie-Hellman key exchange, whatever arithmetic it runs on.
 *
 * The protocol is the same every time: agree on public parameters, compute two
 * public keys, swap them, and combine what arrived with your own private key.
 * Only the arithmetic changes from one kind of exchange to another, so this class
 * runs the protocol and leaves the arithmetic to its subclasses.
 */
public abstract class KeyExchange {

    /**
     * Runs the whole exchange between Alice and Bob, printing every step.
     *
     * @param alicePrivate Alice's private key
     * @param bobPrivate Bob's private key
     */
    public void exchange(int alicePrivate, int bobPrivate) {
        System.out.println("Method: " + getName());
        System.out.println("Public parameters: " + describeParameters());
        System.out.println();

        Object alicePublic = publicKey(alicePrivate);
        System.out.println("Alice's private key is " + alicePrivate + ".");
        System.out.println("Alice's public key is " + alicePublic + ".");
        Object bobPublic = publicKey(bobPrivate);
        System.out.println("Bob's private key is " + bobPrivate + ".");
        System.out.println("Bob's public key is " + bobPublic + ".");
        System.out.println();

        System.out.println("Alice and Bob exchange public keys.");
        System.out.println();

        Object aliceSecret = sharedSecret(bobPublic, alicePrivate);
        System.out.println("Alice combines " + bobPublic + " with her private key: "
            + aliceSecret + ".");
        Object bobSecret = sharedSecret(alicePublic, bobPrivate);
        System.out.println("Bob combines " + alicePublic + " with his private key: "
            + bobSecret + ".");
        System.out.println();

        if (aliceSecret.equals(bobSecret)) {
            System.out.println("Both know shared secret " + aliceSecret + ".");
        } else {
            System.out.println("The secrets do not match.");
        }
    }

    /**
     * Returns the name of this kind of exchange.
     *
     * @return the name
     */
    public abstract String getName();

    /**
     * Returns the public parameters both parties agree on, as text.
     *
     * @return the public parameters
     */
    public abstract String describeParameters();

    /**
     * Returns the largest private key this exchange accepts. The smallest is 1.
     *
     * @return the largest private key
     */
    public abstract int getMaxPrivateKey();

    /**
     * Returns the public key that goes with a private key.
     *
     * @param privateKey the private key
     * @return the public key
     */
    protected abstract Object publicKey(int privateKey);

    /**
     * Combines the other party's public key with your own private key.
     *
     * @param otherPublic the public key that arrived
     * @param privateKey your own private key
     * @return the shared secret
     */
    protected abstract Object sharedSecret(Object otherPublic, int privateKey);
}
