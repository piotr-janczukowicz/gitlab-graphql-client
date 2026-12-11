package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"duoSession\":{\"error\": \"x\"}" + "," + "\"errors\":[\"x\"]"
                    + "," + "\"reason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.duoSession(GitLabCiVariablesSecretsMigrationDuoSessionSelector::error));
        values.add(selector.errors());
        values.add(selector.reason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"), GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
