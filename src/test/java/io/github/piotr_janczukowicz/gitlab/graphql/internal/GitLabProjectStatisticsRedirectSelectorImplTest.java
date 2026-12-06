package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectStatisticsRedirectSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"buildArtifacts\":\"x\"" + "," + "\"containerRegistry\":\"x\"" + "," + "\"packages\":\"x\"" + ","
                    + "\"repository\":\"x\"" + "," + "\"snippets\":\"x\"" + "," + "\"wiki\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectStatisticsRedirectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildArtifacts());
        values.add(selector.containerRegistry());
        values.add(selector.packages());
        values.add(selector.repository());
        values.add(selector.snippets());
        values.add(selector.wiki());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectStatisticsRedirectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectStatisticsRedirectSelectorImpl::new,
                GitLabProjectStatisticsRedirectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }
}
