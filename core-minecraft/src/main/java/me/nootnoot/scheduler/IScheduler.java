package me.nootnoot.scheduler;

public interface IScheduler<T> {

    T run(Runnable run);
    T runLater(Runnable run, long delay);
    T runTimer(Runnable run, long delay, long timer);

}
