package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiToolRuleAccessSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"backgroundAccess\":\"ALLOW\"" + "," + "\"externalSurfaceAccess\":\"ALLOW\"" + ","
                    + "\"localAccess\":\"ALLOW\"" + "," + "\"webAccess\":\"ALLOW\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiToolRuleAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.backgroundAccess());
        values.add(selector.externalSurfaceAccess());
        values.add(selector.localAccess());
        values.add(selector.webAccess());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiToolRuleAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiToolRuleAccessSelectorImpl::new,
                GitLabAiToolRuleAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiBackgroundToolPermission.ALLOW,
                        GitLabAiToolPermission.ALLOW,
                        GitLabAiToolPermission.ALLOW,
                        GitLabAiToolPermission.ALLOW);
    }
}
