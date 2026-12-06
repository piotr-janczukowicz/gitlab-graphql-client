package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSubscriptionsProjectDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiProjectSubscriptionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"downstreamProject\":{\"id\": \"x\"}" + "," + "\"id\":\"x\""
                    + "," + "\"upstreamProject\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiProjectSubscriptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.downstreamProject(GitLabCiSubscriptionsProjectDetailsSelector::id));
        values.add(selector.id());
        values.add(selector.upstreamProject(GitLabCiSubscriptionsProjectDetailsSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiProjectSubscriptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiProjectSubscriptionSelectorImpl::new,
                GitLabCiProjectSubscriptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x");
    }
}
