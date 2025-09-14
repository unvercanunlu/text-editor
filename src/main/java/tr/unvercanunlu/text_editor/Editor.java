package tr.unvercanunlu.text_editor;

import java.util.Optional;

public interface Editor {

  void type(char character);

  void type(String text);

  void delete();

  void delete(int n);

  void undo();

  void redo();

  Optional<String> export();

}
