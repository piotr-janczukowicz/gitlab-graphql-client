package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + "," + "\"authorName\":\"x\"" + ","
            + "\"authoredDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"message\":\"x\"" + "," + "\"sha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabWikiPageVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.authorName());
        values.add(selector.authoredDate());
        values.add(selector.message());
        values.add(selector.sha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWikiPageVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWikiPageVersionSelectorImpl::new,
                GitLabWikiPageVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", OffsetDateTime.parse("2024-05-01T10:15:30Z"), "x", "x");
    }
}
