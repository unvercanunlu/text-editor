package tr.unvercanunlu.text_editor.impl;

import static tr.unvercanunlu.text_editor.model.Action.INSERT;
import static tr.unvercanunlu.text_editor.model.Action.REMOVE;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import tr.unvercanunlu.text_editor.Editor;
import tr.unvercanunlu.text_editor.model.Operation;

@Slf4j
public class TextEditor implements Editor {

  private final StringBuilder content = new StringBuilder();
  private final Deque<Operation<String>> history = new ArrayDeque<>(); // undo stack
  private final Deque<Operation<String>> future = new ArrayDeque<>(); // redo stack

  @Override
  public void type(char character) {
    type(String.valueOf(character));
  }

  @Override
  public synchronized void type(String text) throws IllegalArgumentException {
    validateTyping(text);
    content.append(text);
    log.info("{} characters typed.", text.length());
    history.push(new Operation<>(INSERT, text));
    future.clear();
  }

  @Override
  public void delete() {
    delete(1);
  }

  @Override
  public synchronized void delete(int n) throws IllegalArgumentException {
    validateDeleting(n);
    if (content.isEmpty()) {
      log.warn("No characters to delete available! Skipping...");
      return;
    }
    String removed = content.substring(content.length() - n);
    content.setLength(content.length() - removed.length());
    log.info("{} characters deleted.", removed.length());
    history.push(new Operation<>(REMOVE, removed));
    future.clear();
  }

  @Override
  public synchronized void undo() {
    if (history.isEmpty()) {
      log.warn("No action to undo available! Skipping...");
      return;
    }
    Operation<String> operation = history.pop();
    switch (operation.getAction()) {
      case INSERT -> content.setLength(content.length() - operation.getData().length());
      case REMOVE -> content.append(operation.getData());
    }
    log.info("Undo completed.");
    future.push(operation);
  }

  @Override
  public synchronized void redo() {
    if (future.isEmpty()) {
      log.warn("No action to redo available! Skipping...");
      return;
    }
    Operation<String> operation = future.pop();
    switch (operation.getAction()) {
      case INSERT -> content.append(operation.getData());
      case REMOVE -> content.setLength(content.length() - operation.getData().length());
    }
    log.info("Redo completed.");
    history.push(operation);
  }

  @Override
  public synchronized Optional<String> export() {
    if (content.isEmpty()) {
      log.warn("No content available!");
      return Optional.empty();
    }
    return Optional.of(content.toString());
  }

  private void validateTyping(String text) throws IllegalArgumentException {
    if (text == null || text.isEmpty()) {
      String message = "Invalid input!";
      log.warn(message);
      throw new IllegalArgumentException(message);
    }
  }

  private void validateDeleting(int n) throws IllegalArgumentException, IllegalStateException {
    if (n <= 0 || n > content.length()) {
      String message = "Invalid delete length: " + n;
      log.warn(message);
      throw new IllegalArgumentException(message);
    }
  }

}
