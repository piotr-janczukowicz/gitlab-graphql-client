package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenLocalUpstreamTargetProjectSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenLocalUpstreamTargetProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenLocalUpstreamTargetProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenLocalUpstreamTargetProjectSelectorImpl::new,
                GitLabMavenLocalUpstreamTargetProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
