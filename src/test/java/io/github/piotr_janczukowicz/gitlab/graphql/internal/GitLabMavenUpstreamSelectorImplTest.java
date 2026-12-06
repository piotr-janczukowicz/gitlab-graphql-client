package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenUpstreamSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cacheValidityHours\":1" + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
                    + "\"metadataCacheValidityHours\":1" + "," + "\"name\":\"x\"" + "," + "\"registriesCount\":1" + ","
                    + "\"rulesCount\":1" + "," + "\"url\":\"x\"" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenUpstreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheValidityHours());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.metadataCacheValidityHours());
        values.add(selector.name());
        values.add(selector.registriesCount());
        values.add(selector.rulesCount());
        values.add(selector.url());
        values.add(selector.username());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenUpstreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMavenUpstreamSelectorImpl::new, GitLabMavenUpstreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", 1, "x", 1, 1, "x", "x");
    }
}
