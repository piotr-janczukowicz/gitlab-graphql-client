package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyLinkMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"__typename\":\"NugetDependencyLinkMetadata\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyLinkMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabNugetDependencyLinkMetadataSelector.class, GitLabNugetDependencyLinkMetadataSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyLinkMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyLinkMetadataSelectorImpl::new,
                GitLabDependencyLinkMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
