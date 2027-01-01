package io.github.stupidgiraffe.kizuku.core;

/** Narrow stock-Shizuku compatibility for Android's user-selected app links. */
public final class PackageShellCommandPolicy {
    private PackageShellCommandPolicy() {}
    public static final int TRANSACTION = 0x5f434d44; // IBinder.SHELL_COMMAND_TRANSACTION
    public static boolean allows(String[] args) {
        if (args == null || args.length < 6 || args.length > 518) return false;
        if (!"--user".equals(args[1]) || !("cur".equals(args[2]) || "current".equals(args[2])) ||
            !"--package".equals(args[3]) || args[4] == null || args[4].length() > 255 ||
            !args[4].matches("[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+") ||
            !("true".equals(args[5]) || "false".equals(args[5]))) return false;
        if ("set-app-links-allowed".equals(args[0])) return args.length == 6;
        if (!"set-app-links-user-selection".equals(args[0]) || args.length < 7) return false;
        for (int i = 6; i < args.length; i++) {
            String domain = args[i];
            if ("all".equals(domain)) return args.length == 7;
            if (domain == null || domain.length() > 253 ||
                !domain.matches("(\\*\\.)?[A-Za-z0-9_][A-Za-z0-9_.-]*")) return false;
        }
        return true;
    }
}
