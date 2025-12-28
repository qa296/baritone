/*
 * This file is part of Baritone.
 *
 * Baritone is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Baritone is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Baritone.  If not, see <https://www.gnu.org/licenses/>.
 */

package baritone.api.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class I18n {
    private static final Map<String, String> translations = new HashMap<>();
    private static String currentLanguage = "zh_cn";

    static {
        loadLanguage(currentLanguage);
    }

    private static void loadLanguage(String lang) {
        translations.clear();
        String fileName = "/lang/" + lang + ".properties";
        try (InputStream is = I18n.class.getResourceAsStream(fileName)) {
            if (is != null) {
                Properties props = new Properties();
                props.load(new InputStreamReader(is, StandardCharsets.UTF_8));
                for (String key : props.stringPropertyNames()) {
                    translations.put(key, props.getProperty(key));
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to load language file: " + fileName);
            e.printStackTrace();
        }
    }

    public static String get(String key, Object... args) {
        String translation = translations.getOrDefault(key, key);
        if (args.length > 0) {
            return String.format(translation, args);
        }
        return translation;
    }

    public static void setLanguage(String lang) {
        currentLanguage = lang;
        loadLanguage(lang);
    }

    public static String getCurrentLanguage() {
        return currentLanguage;
    }
}
