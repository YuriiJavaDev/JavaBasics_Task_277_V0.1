package com.yurii.pavlenko;

/**
 * Bootstraps the secret keeper system.
 */
public class KeeperLauncherApp {

    public static void main(String[] args) {
        // Initialize the keeper service
        SecretKeeper keeper = new SecretKeeper();

        // Activate the disclosure process
        keeper.revealSecret();
    }
}