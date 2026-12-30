package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiToolRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actionType\":\"READ\"" + "," + "\"backgroundAccess\":\"ALLOW\""
            + "," + "\"category\":\"x\"" + "," + "\"configuredAccess\":{\"backgroundAccess\": \"ALLOW\"}" + ","
            + "\"defaultAccess\":{\"backgroundAccess\": \"ALLOW\"}" + "," + "\"description\":\"x\"" + ","
            + "\"externalSurfaceAccess\":\"ALLOW\"" + "," + "\"id\":\"x\"" + "," + "\"localAccess\":\"ALLOW\"" + ","
            + "\"name\":\"x\"" + "," + "\"source\":\"GITLAB\"" + "," + "\"webAccess\":\"ALLOW\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiToolRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actionType());
        values.add(selector.backgroundAccess());
        values.add(selector.category());
        values.add(selector.configuredAccess(GitLabAiToolRuleAccessSelector::backgroundAccess));
        values.add(selector.defaultAccess(GitLabAiToolRuleAccessSelector::backgroundAccess));
        values.add(selector.description());
        values.add(selector.externalSurfaceAccess());
        values.add(selector.id());
        values.add(selector.localAccess());
        values.add(selector.name());
        values.add(selector.source());
        values.add(selector.webAccess());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiToolRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiToolRuleSelectorImpl::new, GitLabAiToolRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiToolActionType.READ,
                        GitLabAiBackgroundToolPermission.ALLOW,
                        "x",
                        GitLabAiBackgroundToolPermission.ALLOW,
                        GitLabAiBackgroundToolPermission.ALLOW,
                        "x",
                        GitLabAiToolPermission.ALLOW,
                        "x",
                        GitLabAiToolPermission.ALLOW,
                        "x",
                        GitLabAiToolSource.GITLAB,
                        GitLabAiToolPermission.ALLOW);
    }
}
