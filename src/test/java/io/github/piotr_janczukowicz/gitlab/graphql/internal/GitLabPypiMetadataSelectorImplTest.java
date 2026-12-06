package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPypiMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"authorEmail\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionContentType\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"keywords\":\"x\"" + ","
            + "\"metadataVersion\":\"x\"" + "," + "\"requiredPython\":\"x\"" + "," + "\"summary\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPypiMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authorEmail());
        values.add(selector.description());
        values.add(selector.descriptionContentType());
        values.add(selector.id());
        values.add(selector.keywords());
        values.add(selector.metadataVersion());
        values.add(selector.requiredPython());
        values.add(selector.summary());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPypiMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPypiMetadataSelectorImpl::new, GitLabPypiMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", "x");
    }
}
