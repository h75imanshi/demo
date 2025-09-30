package demo.src.main.java.com.prgi.Service;

import org.jetbrains.annotations.NotNull;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(@NotNull String message) {
        super(message);
    }
}
