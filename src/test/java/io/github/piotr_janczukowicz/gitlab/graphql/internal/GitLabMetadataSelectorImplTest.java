package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceFeatureFlagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKasSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enterprise\":true" + "," + "\"featureFlags\":[{\"enabled\": true}]"
            + "," + "\"kas\":{\"enabled\": true}" + "," + "\"plan\":\"x\"" + "," + "\"revision\":\"x\"" + ","
            + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enterprise());
        values.add(selector.featureFlags(List.of("x"), GitLabInstanceFeatureFlagSelector::enabled));
        values.add(selector.kas(GitLabKasSelector::enabled));
        values.add(selector.plan());
        values.add(selector.revision());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMetadataSelectorImpl::new, GitLabMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of(true), true, "x", "x", "x");
    }
}
