package com.openclassrooms.tajmahal.domain.model;

import java.util.Objects;

public class Account {

    /** The name of the user who left the review. */
    private String username;

    /** The profile picture of the user who left the review. */
    private String picture;

    public Account(String username, String picture) {
        this.username = username;
        this.picture = picture;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Account)) return false;
        Account account = (Account) o;
        return Objects.equals(username, account.username) && Objects.equals(picture, account.picture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, picture);
    }
}
