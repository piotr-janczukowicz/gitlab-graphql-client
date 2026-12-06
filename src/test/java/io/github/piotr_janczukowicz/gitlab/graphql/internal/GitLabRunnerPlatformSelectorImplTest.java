package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerArchitectureSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabRunnerPlatformSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"architectures\":{\"nodes\": [{\"downloadLocation\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"humanReadableName\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabRunnerPlatformSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architectures(Paging.first(1), GitLabRunnerArchitectureSelector::downloadLocation));
        values.add(selector.humanReadableName());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRunnerPlatformSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRunnerPlatformSelectorImpl::new,
                GitLabRunnerPlatformSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null), "x", "x");
    }
}
