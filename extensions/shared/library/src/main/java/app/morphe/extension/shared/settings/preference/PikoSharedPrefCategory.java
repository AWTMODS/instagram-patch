package app.morphe.extension.shared.settings.preference;

import android.content.Context;
import androidx.annotation.NonNull;

public class PikoSharedPrefCategory extends AwtSharedPrefCategory {
    public PikoSharedPrefCategory(@NonNull String name) {
        super(name);
    }

    public PikoSharedPrefCategory(@NonNull Context context, @NonNull String name) {
        super(context, name);
    }
}
