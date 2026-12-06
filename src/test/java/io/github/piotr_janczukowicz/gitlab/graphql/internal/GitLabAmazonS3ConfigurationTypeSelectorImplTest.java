package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAmazonS3ConfigurationTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessKeyXid\":\"x\"" + "," + "\"active\":true" + ","
            + "\"awsRegion\":\"x\"" + "," + "\"bucketName\":\"x\"" + "," + "\"group\":{\"achievementsPath\": \"x\"}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAmazonS3ConfigurationTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessKeyXid());
        values.add(selector.active());
        values.add(selector.awsRegion());
        values.add(selector.bucketName());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAmazonS3ConfigurationTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAmazonS3ConfigurationTypeSelectorImpl::new,
                GitLabAmazonS3ConfigurationTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x", "x", "x", "x");
    }
}
