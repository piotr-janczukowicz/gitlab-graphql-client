package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDeletedRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiDedicatedHostedRunnerFiltersSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"deletedRunners\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"runners\":{\"nodes\": [{\"accessLevel\": \"NOT_PROTECTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"years\":[1]" + "}";

    private static List<Object> readWithArguments(final GitLabCiDedicatedHostedRunnerFiltersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deletedRunners(Paging.first(1), GitLabCiDeletedRunnerSelector::id));
        values.add(selector.runners(Paging.first(1), GitLabCiRunnerSelector::accessLevel));
        values.add(selector.years());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiDedicatedHostedRunnerFiltersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiDedicatedHostedRunnerFiltersSelectorImpl::new,
                GitLabCiDedicatedHostedRunnerFiltersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        List.of(1));
    }
}
