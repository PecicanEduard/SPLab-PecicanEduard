package ro.uvt.info.festivalmanager.commands;

public interface Command<T> {
    T execute();
}