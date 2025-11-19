package me.nootnoot.logging;

public interface ILogger {
    void print(String msg);
    void warn(String msg);
    void error(String msg);
}
