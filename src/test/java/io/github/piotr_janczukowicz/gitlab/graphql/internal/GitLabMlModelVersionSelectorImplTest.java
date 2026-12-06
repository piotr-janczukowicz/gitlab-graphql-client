package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlModelVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"_links\":{\"importPath\": \"x\"}" + "," + "\"artifactsCount\":1"
            + "," + "\"author\":{\"active\": true}" + "," + "\"candidate\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"packageId\":\"x\"" + ","
            + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMlModelVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.links(GitLabMlModelVersionLinksSelector::importPath));
        values.add(selector.artifactsCount());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.candidate(GitLabMlCandidateSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.id());
        values.add(selector.packageId());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMlModelVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMlModelVersionSelectorImpl::new,
                GitLabMlModelVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        1,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
