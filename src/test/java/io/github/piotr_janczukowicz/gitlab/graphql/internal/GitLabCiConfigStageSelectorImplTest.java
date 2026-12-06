package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiConfigStageSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"groups\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groups(Paging.first(1), GitLabCiConfigGroupSelector::name));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigStageSelectorImpl::new, GitLabCiConfigStageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null), "x");
    }
}
