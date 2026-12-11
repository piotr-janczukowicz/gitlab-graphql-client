package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationFailureReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationItemSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":\"x\"" + "," + "\"environment\":\"x\"" + ","
            + "\"failureReason\":\"SECRET_OPERATION_IN_PROGRESS\"" + "," + "\"id\":\"x\"" + "," + "\"secretName\":\"x\""
            + "," + "\"state\":\"WAITING\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"variableKey\":\"x\"" + "," + "\"variableType\":\"ENV_VAR\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiVariablesSecretsMigrationItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch());
        values.add(selector.environment());
        values.add(selector.failureReason());
        values.add(selector.id());
        values.add(selector.secretName());
        values.add(selector.state());
        values.add(selector.updatedAt());
        values.add(selector.variableKey());
        values.add(selector.variableType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationItemSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        GitLabCiVariablesSecretsMigrationFailureReason.SECRET_OPERATION_IN_PROGRESS,
                        "x",
                        "x",
                        GitLabCiVariablesSecretsMigrationItemState.WAITING,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitLabCiVariableType.ENV_VAR);
    }
}
