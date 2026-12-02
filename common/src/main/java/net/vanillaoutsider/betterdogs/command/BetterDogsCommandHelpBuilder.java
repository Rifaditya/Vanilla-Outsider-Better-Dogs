// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs.command;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

/**
 * Dedicated single-purpose builder for interactive Better Dogs command root hints and help output.
 */
public final class BetterDogsCommandHelpBuilder {

    public static final String LEGACY_PERMISSION_LABEL = "(Permission 2)";

    private BetterDogsCommandHelpBuilder() {}

    public static String normalizeLiteral(String literalName) {
        if (literalName == null || literalName.isBlank()) {
            return "betterdogs";
        }
        String normalized = literalName.trim();
        while (normalized.startsWith("/")) {
            normalized = normalized.substring(1);
        }
        normalized = normalized.trim();
        return normalized.isEmpty() ? "betterdogs" : normalized;
    }

    public static Component buildRootHint(String literalName) {
        String lit = normalizeLiteral(literalName);
        String helpCommand = "/" + lit + " help";

        MutableComponent prefix = Component.literal("[Better Dogs]").withStyle(ChatFormatting.GOLD);
        MutableComponent typePart = Component.literal(" Type ");
        MutableComponent commandPart = Component.literal(helpCommand)
                .withStyle(Style.EMPTY
                        .withColor(ChatFormatting.GREEN)
                        .withUnderlined(true)
                        .withClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, helpCommand))
                        .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("Click to suggest " + helpCommand))));
        MutableComponent suffix = Component.literal(" for command reference.");

        return Component.empty()
                .append(prefix)
                .append(typePart)
                .append(commandPart)
                .append(suffix);
    }

    public static Component buildHelpMessage(String literalName) {
        return buildHelpMessage(literalName, LEGACY_PERMISSION_LABEL);
    }

    public static Component buildHelpMessage(String literalName, String permissionLabel) {
        String lit = normalizeLiteral(literalName);
        String permSuffix = (permissionLabel == null || permissionLabel.isBlank())
                ? ""
                : " " + permissionLabel.trim();

        MutableComponent root = Component.empty();
        root.append(Component.literal("--- Vanilla Outsider: Better Dogs Commands ---").withStyle(ChatFormatting.GOLD));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " status",
                "/" + lit + " status",
                "Display categorized summary of companion GameRules"));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " inspect <targets>",
                "/" + lit + " inspect ",
                "Inspect physical traits and voice pitch of targeted dogs"));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " get <rule>",
                "/" + lit + " get ",
                "Query current value of a GameRule"));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " set <rule> <val>",
                "/" + lit + " set ",
                "Modify a GameRule value" + permSuffix));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " reset",
                "/" + lit + " reset",
                "Reset all Better Dogs GameRules to factory defaults" + permSuffix));
        root.append(Component.literal("\n"));
        root.append(buildCommandHelpLine(
                "/" + lit + " reload",
                "/" + lit + " reload",
                "Validate and re-sync active GameRules" + permSuffix));

        return root;
    }

    private static MutableComponent buildCommandHelpLine(String commandText, String suggestPayload, String description) {
        MutableComponent cmdPart = Component.literal(commandText)
                .withStyle(Style.EMPTY
                        .withColor(ChatFormatting.GREEN)
                        .withUnderlined(true)
                        .withClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, suggestPayload))
                        .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("Click to suggest " + suggestPayload.trim()))));
        return Component.empty()
                .append(cmdPart)
                .append(Component.literal(" - " + description));
    }
}
