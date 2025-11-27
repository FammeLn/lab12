package lab12;

import java.io.Serializable;

public class Author extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    public Author(int id, String name) {
        super(id, name);
    }
}
