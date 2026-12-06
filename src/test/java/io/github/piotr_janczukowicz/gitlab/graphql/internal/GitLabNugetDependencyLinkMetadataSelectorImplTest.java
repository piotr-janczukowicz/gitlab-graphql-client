package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNugetDependencyLinkMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"targetFramework\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabNugetDependencyLinkMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.targetFramework());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNugetDependencyLinkMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNugetDependencyLinkMetadataSelectorImpl::new,
                GitLabNugetDependencyLinkMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
