package dev.munebase.dynamickeybinds.util;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.Map;

/** Preserve callers' GLFW values in the public API and saves across Minecraft's move to SDL. */
public final class LegacyKeyCodes {
    private static final Map<Integer, Integer> TO_NATIVE = Map.ofEntries(
        Map.entry( 32, InputConstants.KEY_SPACE), // SPACE
        Map.entry( 39, InputConstants.KEY_APOSTROPHE), // APOSTROPHE
        Map.entry( 44, InputConstants.KEY_COMMA), // COMMA
        Map.entry( 45, InputConstants.KEY_MINUS), // MINUS
        Map.entry( 46, InputConstants.KEY_PERIOD), // PERIOD
        Map.entry( 47, InputConstants.KEY_SLASH), // SLASH
        Map.entry( 48, InputConstants.KEY_0), // 0
        Map.entry( 49, InputConstants.KEY_1), // 1
        Map.entry( 50, InputConstants.KEY_2), // 2
        Map.entry( 51, InputConstants.KEY_3), // 3
        Map.entry( 52, InputConstants.KEY_4), // 4
        Map.entry( 53, InputConstants.KEY_5), // 5
        Map.entry( 54, InputConstants.KEY_6), // 6
        Map.entry( 55, InputConstants.KEY_7), // 7
        Map.entry( 56, InputConstants.KEY_8), // 8
        Map.entry( 57, InputConstants.KEY_9), // 9
        Map.entry( 59, InputConstants.KEY_SEMICOLON), // SEMICOLON
        Map.entry( 61, InputConstants.KEY_EQUALS), // EQUAL
        Map.entry( 65, InputConstants.KEY_A), // A
        Map.entry( 66, InputConstants.KEY_B), // B
        Map.entry( 67, InputConstants.KEY_C), // C
        Map.entry( 68, InputConstants.KEY_D), // D
        Map.entry( 69, InputConstants.KEY_E), // E
        Map.entry( 70, InputConstants.KEY_F), // F
        Map.entry( 71, InputConstants.KEY_G), // G
        Map.entry( 72, InputConstants.KEY_H), // H
        Map.entry( 73, InputConstants.KEY_I), // I
        Map.entry( 74, InputConstants.KEY_J), // J
        Map.entry( 75, InputConstants.KEY_K), // K
        Map.entry( 76, InputConstants.KEY_L), // L
        Map.entry( 77, InputConstants.KEY_M), // M
        Map.entry( 78, InputConstants.KEY_N), // N
        Map.entry( 79, InputConstants.KEY_O), // O
        Map.entry( 80, InputConstants.KEY_P), // P
        Map.entry( 81, InputConstants.KEY_Q), // Q
        Map.entry( 82, InputConstants.KEY_R), // R
        Map.entry( 83, InputConstants.KEY_S), // S
        Map.entry( 84, InputConstants.KEY_T), // T
        Map.entry( 85, InputConstants.KEY_U), // U
        Map.entry( 86, InputConstants.KEY_V), // V
        Map.entry( 87, InputConstants.KEY_W), // W
        Map.entry( 88, InputConstants.KEY_X), // X
        Map.entry( 89, InputConstants.KEY_Y), // Y
        Map.entry( 90, InputConstants.KEY_Z), // Z
        Map.entry( 91, InputConstants.KEY_LBRACKET), // LEFT_BRACKET
        Map.entry( 92, InputConstants.KEY_BACKSLASH), // BACKSLASH
        Map.entry( 93, InputConstants.KEY_RBRACKET), // RIGHT_BRACKET
        Map.entry( 96, InputConstants.KEY_GRAVE), // GRAVE_ACCENT
        Map.entry(256, InputConstants.KEY_ESCAPE), // ESCAPE
        Map.entry(257, InputConstants.KEY_RETURN), // ENTER
        Map.entry(258, InputConstants.KEY_TAB), // TAB
        Map.entry(259, InputConstants.KEY_BACKSPACE), // BACKSPACE
        Map.entry(260, InputConstants.KEY_INSERT), // INSERT
        Map.entry(261, InputConstants.KEY_DELETE), // DELETE
        Map.entry(262, InputConstants.KEY_RIGHT), // RIGHT
        Map.entry(263, InputConstants.KEY_LEFT), // LEFT
        Map.entry(264, InputConstants.KEY_DOWN), // DOWN
        Map.entry(265, InputConstants.KEY_UP), // UP
        Map.entry(266, InputConstants.KEY_PAGEUP), // PAGE_UP
        Map.entry(267, InputConstants.KEY_PAGEDOWN), // PAGE_DOWN
        Map.entry(268, InputConstants.KEY_HOME), // HOME
        Map.entry(269, InputConstants.KEY_END), // END
        Map.entry(280, InputConstants.KEY_CAPSLOCK), // CAPS_LOCK
        Map.entry(281, InputConstants.KEY_SCROLLLOCK), // SCROLL_LOCK
        Map.entry(282, InputConstants.KEY_NUMLOCK), // NUM_LOCK
        Map.entry(283, InputConstants.KEY_PRINTSCREEN), // PRINT_SCREEN
        Map.entry(284, InputConstants.KEY_PAUSE), // PAUSE
        Map.entry(290, InputConstants.KEY_F1), // F1
        Map.entry(291, InputConstants.KEY_F2), // F2
        Map.entry(292, InputConstants.KEY_F3), // F3
        Map.entry(293, InputConstants.KEY_F4), // F4
        Map.entry(294, InputConstants.KEY_F5), // F5
        Map.entry(295, InputConstants.KEY_F6), // F6
        Map.entry(296, InputConstants.KEY_F7), // F7
        Map.entry(297, InputConstants.KEY_F8), // F8
        Map.entry(298, InputConstants.KEY_F9), // F9
        Map.entry(299, InputConstants.KEY_F10), // F10
        Map.entry(300, InputConstants.KEY_F11), // F11
        Map.entry(301, InputConstants.KEY_F12), // F12
        Map.entry(302, InputConstants.KEY_F13), // F13
        Map.entry(303, InputConstants.KEY_F14), // F14
        Map.entry(304, InputConstants.KEY_F15), // F15
        Map.entry(305, InputConstants.KEY_F16), // F16
        Map.entry(306, InputConstants.KEY_F17), // F17
        Map.entry(307, InputConstants.KEY_F18), // F18
        Map.entry(308, InputConstants.KEY_F19), // F19
        Map.entry(309, InputConstants.KEY_F20), // F20
        Map.entry(310, InputConstants.KEY_F21), // F21
        Map.entry(311, InputConstants.KEY_F22), // F22
        Map.entry(312, InputConstants.KEY_F23), // F23
        Map.entry(313, InputConstants.KEY_F24), // F24
        Map.entry(320, InputConstants.KEY_NUMPAD0), // KP_0
        Map.entry(321, InputConstants.KEY_NUMPAD1), // KP_1
        Map.entry(322, InputConstants.KEY_NUMPAD2), // KP_2
        Map.entry(323, InputConstants.KEY_NUMPAD3), // KP_3
        Map.entry(324, InputConstants.KEY_NUMPAD4), // KP_4
        Map.entry(325, InputConstants.KEY_NUMPAD5), // KP_5
        Map.entry(326, InputConstants.KEY_NUMPAD6), // KP_6
        Map.entry(327, InputConstants.KEY_NUMPAD7), // KP_7
        Map.entry(328, InputConstants.KEY_NUMPAD8), // KP_8
        Map.entry(329, InputConstants.KEY_NUMPAD9), // KP_9
        Map.entry(332, InputConstants.KEY_MULTIPLY), // KP_MULTIPLY
        Map.entry(334, InputConstants.KEY_ADD), // KP_ADD
        Map.entry(335, InputConstants.KEY_NUMPADENTER), // KP_ENTER
        Map.entry(336, InputConstants.KEY_NUMPADEQUALS), // KP_EQUAL
        Map.entry(340, InputConstants.KEY_LSHIFT), // LEFT_SHIFT
        Map.entry(341, InputConstants.KEY_LCONTROL), // LEFT_CONTROL
        Map.entry(342, InputConstants.KEY_LALT), // LEFT_ALT
        Map.entry(343, InputConstants.KEY_LGUI), // LEFT_SUPER
        Map.entry(344, InputConstants.KEY_RSHIFT), // RIGHT_SHIFT
        Map.entry(345, InputConstants.KEY_RCONTROL), // RIGHT_CONTROL
        Map.entry(346, InputConstants.KEY_RALT), // RIGHT_ALT
        Map.entry(347, InputConstants.KEY_RGUI) // RIGHT_SUPER
    );
    private static final Map<Integer, Integer> TO_LEGACY = new HashMap<>();

    static {
        TO_NATIVE.forEach((legacy, nativeKey) -> TO_LEGACY.put(nativeKey, legacy));
    }

    private LegacyKeyCodes() {}

    public static boolean isSupported(int key) {
        return key == -1 || key == 0 || TO_NATIVE.containsKey(key);
    }

    public static int toNative(int key) {
        return TO_NATIVE.getOrDefault(key, InputConstants.UNKNOWN.getValue());
    }

    public static int toLegacy(InputConstants.Key key) {
        if (key.getType() != InputConstants.Type.KEYBOARD) return -1;
        return TO_LEGACY.getOrDefault(key.getValue(), -1);
    }
}
