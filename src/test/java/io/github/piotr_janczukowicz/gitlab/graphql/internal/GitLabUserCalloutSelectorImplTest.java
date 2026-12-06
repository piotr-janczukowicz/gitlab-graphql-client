package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutFeatureNameEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserCalloutSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dismissedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"featureName\":\"GKE_CLUSTER_INTEGRATION\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserCalloutSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dismissedAt());
        values.add(selector.featureName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserCalloutSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabUserCalloutSelectorImpl::new, GitLabUserCalloutSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabUserCalloutFeatureNameEnum.GKE_CLUSTER_INTEGRATION);
    }
}
