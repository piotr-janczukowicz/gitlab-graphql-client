package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdatePackagesCleanupPolicyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"packagesCleanupPolicy\":{\"deleteGenericPackagesNotDownloadedInDays\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabUpdatePackagesCleanupPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.packagesCleanupPolicy(
                GitLabPackagesCleanupPolicySelector::deleteGenericPackagesNotDownloadedInDays));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpdatePackagesCleanupPolicyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpdatePackagesCleanupPolicyPayloadSelectorImpl::new,
                GitLabUpdatePackagesCleanupPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), 1);
    }
}
