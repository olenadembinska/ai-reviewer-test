package com.olena.service;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    private Map<Integer, String> users = new HashMap<>();

    public UserService() {
        users.put(1, "alice");
        users.put(2, "bob");
    }

    public String getUser(int id) {
        return users.get(id).toUpperCase();
    }

    public String addUser(int id, String name) {
        users.put(id, name);
        return "OK";
    }
}