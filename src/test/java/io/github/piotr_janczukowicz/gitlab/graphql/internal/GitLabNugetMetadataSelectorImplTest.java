package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNugetMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"iconUrl\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"licenseUrl\":\"x\"" + "," + "\"projectUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabNugetMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.iconUrl());
        values.add(selector.id());
        values.add(selector.licenseUrl());
        values.add(selector.projectUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNugetMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabNugetMetadataSelectorImpl::new, GitLabNugetMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
