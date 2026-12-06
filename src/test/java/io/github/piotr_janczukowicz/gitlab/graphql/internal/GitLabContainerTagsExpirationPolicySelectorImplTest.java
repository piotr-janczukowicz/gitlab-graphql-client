package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyCadenceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyKeepEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyOlderThanEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerTagsExpirationPolicySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"cadence\":\"EVERY_DAY\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enabled\":true" + "," + "\"keepN\":\"ONE_TAG\"" + ","
            + "\"nameRegex\":\"x\"" + "," + "\"nameRegexKeep\":\"x\"" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"olderThan\":\"ONE_DAY\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerTagsExpirationPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cadence());
        values.add(selector.createdAt());
        values.add(selector.enabled());
        values.add(selector.keepN());
        values.add(selector.nameRegex());
        values.add(selector.nameRegexKeep());
        values.add(selector.nextRunAt());
        values.add(selector.olderThan());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerTagsExpirationPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerTagsExpirationPolicySelectorImpl::new,
                GitLabContainerTagsExpirationPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabContainerExpirationPolicyCadenceEnum.EVERY_DAY,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabContainerExpirationPolicyKeepEnum.ONE_TAG,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabContainerExpirationPolicyOlderThanEnum.ONE_DAY,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
