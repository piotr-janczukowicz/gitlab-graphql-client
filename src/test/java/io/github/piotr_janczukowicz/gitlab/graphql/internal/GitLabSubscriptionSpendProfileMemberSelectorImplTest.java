package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionSpendProfileMemberSelectorImplTest {

    private static final String RESPONSE = "{" + "\"user\":{\"active\": true}" + "," + "\"userId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionSpendProfileMemberSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileMemberSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileMemberSelectorImpl::new,
                GitLabSubscriptionSpendProfileMemberSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
