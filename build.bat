pandoc --variable=monofont:Consolas --highlight-style haddock --reference-doc custom-reference.pptx in.md -o out.pptx && open -a "Microsoft PowerPoint.app" out.pptx
