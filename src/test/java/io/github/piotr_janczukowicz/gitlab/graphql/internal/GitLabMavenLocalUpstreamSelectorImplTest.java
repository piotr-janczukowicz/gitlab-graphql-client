package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamTargetGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamTargetProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenLocalUpstreamSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cacheValidityHours\":1" + "," + "\"id\":\"x\"" + ","
            + "\"localGroup\":{\"fullPath\": \"x\"}" + "," + "\"localProject\":{\"fullPath\": \"x\"}" + ","
            + "\"metadataCacheValidityHours\":1" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenLocalUpstreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheValidityHours());
        values.add(selector.id());
        values.add(selector.localGroup(GitLabMavenLocalUpstreamTargetGroupSelector::fullPath));
        values.add(selector.localProject(GitLabMavenLocalUpstreamTargetProjectSelector::fullPath));
        values.add(selector.metadataCacheValidityHours());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenLocalUpstreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenLocalUpstreamSelectorImpl::new,
                GitLabMavenLocalUpstreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", "x", 1, "x");
    }
}
