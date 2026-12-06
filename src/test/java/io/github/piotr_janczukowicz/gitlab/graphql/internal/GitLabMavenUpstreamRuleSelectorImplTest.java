package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamPatternType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamTargetCoordinate;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenUpstreamRuleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"pattern\":\"x\"" + ","
                    + "\"patternType\":\"WILDCARD\"" + "," + "\"targetCoordinate\":\"GROUP_ID\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenUpstreamRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.pattern());
        values.add(selector.patternType());
        values.add(selector.targetCoordinate());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenUpstreamRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenUpstreamRuleSelectorImpl::new,
                GitLabMavenUpstreamRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        GitLabMavenUpstreamPatternType.WILDCARD,
                        GitLabMavenUpstreamTargetCoordinate.GROUP_ID);
    }
}
