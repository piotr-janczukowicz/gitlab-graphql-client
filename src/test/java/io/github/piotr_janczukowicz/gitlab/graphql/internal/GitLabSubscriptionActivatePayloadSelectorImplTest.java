package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionFutureEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionActivatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"futureSubscriptions\":[{\"company\": \"x\"}]" + "," + "\"license\":{\"activatedAt\": \"2024-05-01\"}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionActivatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.futureSubscriptions(GitLabSubscriptionFutureEntrySelector::company));
        values.add(selector.license(GitLabCurrentLicenseSelector::activatedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionActivatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionActivatePayloadSelectorImpl::new,
                GitLabSubscriptionActivatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of("x"), LocalDate.of(2024, 5, 1));
    }
}
