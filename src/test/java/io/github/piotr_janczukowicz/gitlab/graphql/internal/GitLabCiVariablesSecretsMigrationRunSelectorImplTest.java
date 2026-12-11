package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationRunSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdCount\":1" + "," + "\"duoSessions\":[{\"error\": \"x\"}]"
            + "," + "\"failedCount\":1" + "," + "\"id\":\"x\"" + ","
            + "\"items\":{\"nodes\": [{\"branch\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"state\":\"RUNNING\"" + "," + "\"waitingCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiVariablesSecretsMigrationRunSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdCount());
        values.add(selector.duoSessions(GitLabCiVariablesSecretsMigrationDuoSessionSelector::error));
        values.add(selector.failedCount());
        values.add(selector.id());
        values.add(selector.items(Paging.first(1), GitLabCiVariablesSecretsMigrationItemSelector::branch));
        values.add(selector.state());
        values.add(selector.waitingCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablesSecretsMigrationRunSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablesSecretsMigrationRunSelectorImpl::new,
                GitLabCiVariablesSecretsMigrationRunSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        List.of("x"),
                        1,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        GitLabCiVariablesSecretsMigrationRunState.RUNNING,
                        1);
    }
}
