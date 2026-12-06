package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutFeatureName;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserGroupCalloutSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dismissedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"featureName\":\"APPROACHING_SEAT_COUNT_THRESHOLD\"" + "," + "\"groupId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserGroupCalloutSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dismissedAt());
        values.add(selector.featureName());
        values.add(selector.groupId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserGroupCalloutSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserGroupCalloutSelectorImpl::new,
                GitLabUserGroupCalloutSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabUserGroupCalloutFeatureName.APPROACHING_SEAT_COUNT_THRESHOLD,
                        "x");
    }
}
