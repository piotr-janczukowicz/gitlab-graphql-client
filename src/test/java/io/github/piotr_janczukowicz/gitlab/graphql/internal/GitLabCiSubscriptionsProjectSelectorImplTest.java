package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiSubscriptionsProjectSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"downstreamProject\":{\"actualRepositorySizeLimit\": 1.5}"
                    + "," + "\"id\":\"x\"" + "," + "\"upstreamProject\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabCiSubscriptionsProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.downstreamProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.id());
        values.add(selector.upstreamProject(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiSubscriptionsProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiSubscriptionsProjectSelectorImpl::new,
                GitLabCiSubscriptionsProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, 1.5, "x", 1.5);
    }
}
