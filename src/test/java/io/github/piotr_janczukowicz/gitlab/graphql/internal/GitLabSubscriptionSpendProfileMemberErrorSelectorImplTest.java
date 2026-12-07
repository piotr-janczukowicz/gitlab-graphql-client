package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionSpendProfileMemberErrorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"currentSpendProfile\":{\"id\": \"x\"}" + "," + "\"message\":\"x\""
            + "," + "\"reason\":\"IN_OTHER_SPEND_PROFILE\"" + "," + "\"user\":{\"active\": true}" + ","
            + "\"userId\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabSubscriptionSpendProfileMemberErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentSpendProfile(GitLabSubscriptionSpendProfileSelector::id));
        values.add(selector.message());
        values.add(selector.reason());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileMemberErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileMemberErrorSelectorImpl::new,
                GitLabSubscriptionSpendProfileMemberErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", GitLabSubscriptionSpendProfileMemberErrorReason.IN_OTHER_SPEND_PROFILE, true, "x");
    }
}
