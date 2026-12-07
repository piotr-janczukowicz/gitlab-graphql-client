package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionSpendProfileMovedMemberSelectorImplTest {

    private static final String RESPONSE = "{" + "\"previousSpendProfile\":{\"id\": \"x\"}" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userId\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabSubscriptionSpendProfileMovedMemberSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.previousSpendProfile(GitLabSubscriptionSpendProfileSelector::id));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileMovedMemberSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileMovedMemberSelectorImpl::new,
                GitLabSubscriptionSpendProfileMovedMemberSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x");
    }
}
