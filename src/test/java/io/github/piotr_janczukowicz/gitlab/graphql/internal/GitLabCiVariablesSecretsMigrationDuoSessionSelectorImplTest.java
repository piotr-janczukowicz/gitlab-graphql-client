package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationDuoSessionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"error\":\"x\"" + "," + "\"errorReason\":\"NO_SECRETS_CREATED\""
            + "," + "\"id\":\"x\"" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"secretNames\":[\"x\"]" + "," + "\"status\":\"CREATED\"" + "," + "\"workflowId\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error());
        values.add(selector.errorReason());
        values.add(selector.id());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.secretNames());
        values.add(selector.status());
        values.add(selector.workflowId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationDuoSessionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.NO_SECRETS_CREATED,
                        "x",
                        true,
                        List.of("x"),
                        GitLabDuoWorkflowStatus.CREATED,
                        "x");
    }
}
