// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.1.2
package net.vanillaoutsider.betterdogs.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

/**
 * Dedicated single-purpose tab-completion and rule normalization facade delegating to BetterDogsCommand's GameRuleCommandBridge.
 */
public class CommandSuggestionsHelper {

    public static List<String> getAllRules() {
        return List.copyOf(BetterDogsCommand.getBridge().getRegisteredKeys());
    }

    public static boolean isBooleanRule(String ruleName) {
        GameRuleCommandBridge.RuleEntry entry = BetterDogsCommand.getBridge().getRuleEntry(ruleName);
        return entry != null && entry.getType() == GameRuleCommandBridge.Type.BOOLEAN;
    }

    public static boolean isIntegerRule(String ruleName) {
        GameRuleCommandBridge.RuleEntry entry = BetterDogsCommand.getBridge().getRuleEntry(ruleName);
        return entry != null && entry.getType() == GameRuleCommandBridge.Type.INTEGER;
    }

    public static boolean isKnownRule(String ruleName) {
        return BetterDogsCommand.getBridge().getRuleEntry(ruleName) != null;
    }

    public static String normalizeRuleName(String input) {
        if (input == null) {
            return "";
        }
        GameRuleCommandBridge.RuleEntry entry = BetterDogsCommand.getBridge().getRuleEntry(input);
        if (entry != null) {
            return entry.getKey();
        }
        String clean = input.trim().toLowerCase(Locale.ROOT);
        if (clean.startsWith("vanilla-outsider-better-dogs:")) {
            clean = clean.substring("vanilla-outsider-better-dogs:".length());
        } else if (clean.startsWith("betterdogs:")) {
            clean = clean.substring("betterdogs:".length());
        }
        return clean;
    }

    public static CompletableFuture<Suggestions> suggestRules(CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.suggest(getAllRules(), builder);
    }

    public static CompletableFuture<Suggestions> suggestValues(CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) {
        try {
            String ruleArg = context.getArgument("rule", String.class);
            if (isBooleanRule(ruleArg)) {
                return SharedSuggestionProvider.suggest(Arrays.asList("true", "false"), builder);
            } else if (isIntegerRule(ruleArg)) {
                return SharedSuggestionProvider.suggest(Arrays.asList("0", "1", "10", "50", "100"), builder);
            }
        } catch (Exception ignored) {
        }
        return SharedSuggestionProvider.suggest(Arrays.asList("true", "false", "0", "1", "10", "50", "100"), builder);
    }
}
