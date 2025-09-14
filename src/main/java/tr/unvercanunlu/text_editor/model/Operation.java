package tr.unvercanunlu.text_editor.model;

import java.util.Objects;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class Operation<T> {

  @Getter
  private final Action action;

  @Getter
  @Setter
  private T data;

  public Operation(Action action, T data) {
    this.action = Objects.requireNonNull(action, "Action missing!");
    this.data = data;
  }

}
