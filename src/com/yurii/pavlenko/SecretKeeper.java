package com.yurii.pavlenko;

/**
 * Manages confidential data with controlled disclosure mechanisms.
 */
public class SecretKeeper {
    // Private field containing the sensitive information
    private String hiddenSecret = "Java is cool!";

    /**
     * Reveals the hidden secret using a method-scoped local class.
     */
    public void revealSecret() {
        /**
         * Local class TruthRevealer.
         * Acts as a temporary agent to process private outer data.
         */
        class TruthRevealer {
            /**
             * Accesses and prints the private field of the enclosing SecretKeeper instance.
             */
            public void printSecret() {
                // Accessing private member of the outer class
                System.out.println(hiddenSecret);
            }
        }

        // Instantiate the temporary agent and perform the task
        TruthRevealer agent = new TruthRevealer();
        agent.printSecret();
    }
}