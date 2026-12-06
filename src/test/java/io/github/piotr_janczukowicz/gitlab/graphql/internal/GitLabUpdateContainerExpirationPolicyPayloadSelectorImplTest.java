package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyCadenceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerTagsExpirationPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabUpdateContainerExpirationPolicyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"containerExpirationPolicy\":{\"cadence\": \"EVERY_DAY\"}" + ","
            + "\"containerTagsExpirationPolicy\":{\"cadence\": \"EVERY_DAY\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabUpdateContainerExpirationPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.containerExpirationPolicy(GitLabContainerExpirationPolicySelector::cadence));
        values.add(selector.containerTagsExpirationPolicy(GitLabContainerTagsExpirationPolicySelector::cadence));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpdateContainerExpirationPolicyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpdateContainerExpirationPolicyPayloadSelectorImpl::new,
                GitLabUpdateContainerExpirationPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabContainerExpirationPolicyCadenceEnum.EVERY_DAY,
                        GitLabContainerExpirationPolicyCadenceEnum.EVERY_DAY,
                        List.of("x"));
    }
}
