package com.huongdanjava.springboot.springai;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class HuongDanJava {

  private Map<String, Integer> users = new ConcurrentHashMap<>();

  @McpTool(
      name = "addUser",
      description = "Add a user with an age to the list. Need to specify user name and age of user")
  public String addUser(
      @McpToolParam(description = "User's name") String name,
      @McpToolParam(description = "User's age") int age) {
    users.put(name, age);

    return "Welcome, " + name;
  }

  @McpTool(name = "getAge", description = "Base on the name in the input, return age of user")
  public String getAge(@McpToolParam(description = "User's name") String name) {
    Integer age = users.get(name);

    if (age == null) {
      return "No user found!";
    }

    return String.format("%s is %s years old", name, age);
  }
}
