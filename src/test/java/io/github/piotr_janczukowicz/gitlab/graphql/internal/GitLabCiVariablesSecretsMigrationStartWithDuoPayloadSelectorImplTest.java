package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationStartErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"errorReason\":\"RUN_IN_PROGRESS\"" + "," + "\"errors\":[\"x\"]" + "," + "\"reason\":\"INELIGIBLE\""
            + "," + "\"run\":{\"createdCount\": 1}" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errorReason());
        values.add(selector.errors());
        values.add(selector.reason());
        values.add(selector.run(GitLabCiVariablesSecretsMigrationRunSelector::createdCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabCiVariablesSecretsMigrationStartErrorReason.RUN_IN_PROGRESS,
                        List.of("x"),
                        GitLabSecretsManagerWriteDenialReason.INELIGIBLE,
                        1);
    }
}
